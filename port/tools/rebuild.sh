CP=$(cat /tmp/cp.txt | sed "s|:/workspace/project/LxBox/app/build/app/tmp/kotlin-classes/debug||")
compile() { find /tmp/work -name "*.java" | sort > /tmp/sw.txt; rm -rf /tmp/jow && mkdir /tmp/jow && javac -nowarn -Xmaxerrs 10000 -d /tmp/jow -cp "$CP" @/tmp/sw.txt 2> /tmp/ew.err; echo "[$1] errors: $(grep -c "error:" /tmp/ew.err)"; }
bash /tmp/pipeline.sh > /tmp/pipe.log 2>&1 || { echo "pipeline1 failed"; exit 1; }
cp /tmp/support/*.java /tmp/work/com/leadaxe/lxbox/support/
compile decompile
python3 /tmp/fixvars.py > /tmp/fv.log 2>&1; compile vars1
python3 /tmp/fixdefault2.py > /tmp/fd.log 2>&1; compile default
python3 /tmp/fixcont.py > /tmp/fc.log 2>&1; cp /tmp/support/*.java /tmp/work/com/leadaxe/lxbox/support/; compile cont
python3 /tmp/fixrecv.py > /tmp/fr.log 2>&1; compile recv
python3 /tmp/fixvars.py > /tmp/fv.log 2>&1; compile vars2
for i in 1 2 3; do python3 /tmp/fixmethodcast.py >/dev/null 2>&1; python3 /tmp/fixcast.py >/dev/null 2>&1; compile cast$i; done
python3 /tmp/fixmref.py probe > /tmp/mr.log 2>&1; compile probe
python3 /tmp/fixmref.py apply >> /tmp/mr.log 2>&1; compile mref
python3 /tmp/fixmref3.py 0 > /tmp/mr3.log 2>&1; compile mref3
