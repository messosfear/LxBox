set -x
CP=$(cat /tmp/cp.txt | sed 's|:/workspace/project/LxBox/app/build/app/tmp/kotlin-classes/debug||')
compile() { find /tmp/work -name "*.java" | sort > /tmp/sw.txt; rm -rf /tmp/jow; mkdir /tmp/jow; javac -Xdiags:verbose -nowarn -Xmaxerrs 10000 -d /tmp/jow -cp "$CP" @/tmp/sw.txt 2> /tmp/ew.err; echo "ERRORS: $(grep -c 'error:' /tmp/ew.err)"; }
rm -rf /tmp/work && cp -r /tmp/work_ck3 /tmp/work
compile
python3 /tmp/fixlambda3.py; python3 /tmp/fixnames.py | tail -1; compile
python3 /tmp/fixdecl.py; python3 /tmp/fixcast.py; compile
python3 /tmp/fixunres.py; compile
