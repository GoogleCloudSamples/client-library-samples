// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package com.google.cloud.cloudprofiler.v2;

// [START cloudprofiler_v2_profilerservice_offlineprofile_create]
import com.google.devtools.cloudprofiler.v2.Deployment;
import com.google.devtools.cloudprofiler.v2.Profile;
import com.google.devtools.cloudprofiler.v2.ProfileType;
import com.google.devtools.cloudprofiler.v2.ProfilerServiceClient;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.Duration;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.zip.GZIPOutputStream;

public class CreateOfflineProfile {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    createOfflineProfile(projectId);
  }

  /** Creates an offline CPU profile in Cloud Profiler for the given project. */
  public static void createOfflineProfile(String projectId) throws IOException {
    try (ProfilerServiceClient client = ProfilerServiceClient.create()) {
      String parent = "projects/" + projectId;

      Deployment deployment =
          Deployment.newBuilder()
              .setProjectId(projectId)
              .setTarget("example-service")
              .putLabels("zone", "us-central1-a")
              .putLabels("language", "go")
              .build();

      Profile profile =
          Profile.newBuilder()
              .setProfileType(ProfileType.CPU)
              .setDuration(Duration.newBuilder().setSeconds(60).build())
              .setProfileBytes(buildPprofProfileBytes())
              .setDeployment(deployment)
              .build();

      Profile response = client.createOfflineProfile(parent, profile);
      System.out.println("Created offline profile: " + response.getName());
      System.out.println("Profile Type: " + response.getProfileType());
    }
  }

  private static byte[] encodeValueType(int typeIndex, int unitIndex) throws IOException {
    ByteArrayOutputStream out = new ByteArrayOutputStream();
    CodedOutputStream coded = CodedOutputStream.newInstance(out);
    coded.writeInt64(1, typeIndex);
    coded.writeInt64(2, unitIndex);
    coded.flush();
    return out.toByteArray();
  }

  private static ByteString buildPprofProfileBytes() throws IOException {
    ByteArrayOutputStream protoOut = new ByteArrayOutputStream();
    CodedOutputStream coded = CodedOutputStream.newInstance(protoOut);

    byte[] samplesType = encodeValueType(1, 2);
    byte[] cpuType = encodeValueType(3, 4);
    coded.writeByteArray(1, samplesType);
    coded.writeByteArray(1, cpuType);

    ByteArrayOutputStream fnOut = new ByteArrayOutputStream();
    CodedOutputStream fnCoded = CodedOutputStream.newInstance(fnOut);
    fnCoded.writeUInt64(1, 1L);
    fnCoded.writeInt64(2, 5L);
    fnCoded.writeInt64(3, 5L);
    fnCoded.writeInt64(4, 6L);
    fnCoded.writeInt64(5, 1L);
    fnCoded.flush();
    coded.writeByteArray(5, fnOut.toByteArray());

    ByteArrayOutputStream lineOut = new ByteArrayOutputStream();
    CodedOutputStream lineCoded = CodedOutputStream.newInstance(lineOut);
    lineCoded.writeUInt64(1, 1L);
    lineCoded.writeInt64(2, 1L);
    lineCoded.flush();

    ByteArrayOutputStream locOut = new ByteArrayOutputStream();
    CodedOutputStream locCoded = CodedOutputStream.newInstance(locOut);
    locCoded.writeUInt64(1, 1L);
    locCoded.writeByteArray(4, lineOut.toByteArray());
    locCoded.flush();
    coded.writeByteArray(4, locOut.toByteArray());

    ByteArrayOutputStream sampleOut = new ByteArrayOutputStream();
    CodedOutputStream sampleCoded = CodedOutputStream.newInstance(sampleOut);
    sampleCoded.writeUInt64(1, 1L);
    sampleCoded.writeInt64(2, 1L);
    sampleCoded.writeInt64(2, 10_000_000L);
    sampleCoded.flush();
    coded.writeByteArray(2, sampleOut.toByteArray());

    String[] strings = {"", "samples", "count", "cpu", "nanoseconds", "main", "main.go"};
    for (String s : strings) {
      coded.writeString(6, s);
    }

    coded.writeInt64(9, System.currentTimeMillis() * 1_000_000L);
    coded.writeInt64(10, 60_000_000_000L);
    coded.writeByteArray(11, cpuType);
    coded.writeInt64(12, 10_000_000L);
    coded.flush();

    ByteArrayOutputStream gzipOut = new ByteArrayOutputStream();
    try (GZIPOutputStream gzip = new GZIPOutputStream(gzipOut)) {
      gzip.write(protoOut.toByteArray());
    }
    return ByteString.copyFrom(gzipOut.toByteArray());
  }
}
// [END cloudprofiler_v2_profilerservice_offlineprofile_create]