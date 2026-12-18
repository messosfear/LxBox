CP=$(cat /tmp/cp.txt | sed 's|:/workspace/project/LxBox/app/build/app/tmp/kotlin-classes/debug||')
bash /tmp/pipeline.sh > /tmp/pipe.log 2>&1 || { echo "pipeline1 failed"; exit 1; }
cp /tmp/support/*.java /tmp/work/com/leadaxe/lxbox/support/
compile() { find /tmp/work -name "*.java" | sort > /tmp/sw.txt; rm -rf /tmp/jow && mkdir /tmp/jow && javac -nowarn -Xmaxerrs 10000 -d /tmp/jow -cp "$CP" @/tmp/sw.txt 2> /tmp/ew.err; echo "errors: $(grep -c 'error:' /tmp/ew.err)"; }
compile
python3 /tmp/fixvars.py > /tmp/fv.log 2>&1; compile
python3 /tmp/fixdefault2.py > /tmp/fd.log 2>&1; compile
python3 /tmp/fixcont.py > /tmp/fc.log 2>&1; cp /tmp/support/*.java /tmp/work/com/leadaxe/lxbox/support/; compile
python3 /tmp/fixrecv.py > /tmp/fr.log 2>&1; compile
python3 /tmp/fixvars.py > /tmp/fv.log 2>&1; compile
