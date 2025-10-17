sudo apt update
java -version
sudo apt install OpenJDK-11-jdk -y

wget https://downloads.apache.org/hadoop/common/hadoop-3.3.6/hadoop-3.3.6.tar.gz
tar -xvzf Hadoop-3.3.6.tar.gz
mv Hadoop-3.3.6 Hadoop


nano ~/.bashrc
export HADOOP_HOME=~/hadoop
export PATH=$PATH:$HADOOP_HOME/bin:$HADOOP_HOME/sbin
export JAVA_HOME=/usr/lib/jvm/java-11-openjdk-amd64

source ~/.bashrc
hadoop version
mkdir input
 cd input
    nano sample.text
cd ..
hadoop jar $HADOOP_HOME/share/hadoop/mapreduce/hadoop-mapreduce-examples-3.3.6.jar wordcount input output
cat output/part-r-00000