set -x
rm -rf /tmp/work && cp -r /tmp/vf5 /tmp/work
python3 /tmp/fixall.py
python3 /tmp/fixreuse.py
cd /tmp/work
sed -i 's/private final <unrepresentable> callback;/private final NetworkCallback callback;/' com/leadaxe/lxbox/vpn/WifiNetworkObserver.java
sed -i 's/private final <unrepresentable> receiver;/private final BroadcastReceiver receiver;/' com/leadaxe/lxbox/vpn/BoxService.java
sed -i 's/<unrepresentable> this\$0, VpnPlugin this\$1/Object this$0, VpnPlugin this$1/' com/leadaxe/lxbox/vpn/VpnPlugin.java
grep -rl "(<unrepresentable>)" . | xargs -r sed -i 's/(<unrepresentable>)//g'
grep -rn "<unrepresentable>" . | head
sed -i 's/Result result, boolean var5$/Result result, boolean long_/; s/if (long) {/if (long_) {/' com/leadaxe/lxbox/vpn/BgClient.java
sed -i 's/Result result, boolean var3) {/Result result, boolean long_) {/; s/call.arguments, result, long);/call.arguments, result, long_);/' com/leadaxe/lxbox/vpn/VpnPlugin.java
python3 /tmp/fix12.py
python3 /tmp/fix13.py
python3 /tmp/fix14.py
python3 /tmp/fix15.py
python3 /tmp/fix16.py
mkdir -p /tmp/work/com/leadaxe/lxbox/support
cp /tmp/support/*.java /tmp/work/com/leadaxe/lxbox/support/
find /tmp/work -name "*.java" | sort > /tmp/sw.txt
