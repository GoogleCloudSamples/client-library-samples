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

package com.google.cloud.securitycentermanagement.v1;

// [START securitycentermanagement_v1_securitycentermanagement_eventthreatdetectioncustommodule_create]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.securitycentermanagement.v1.SecurityCenterManagementClient;
import com.google.protobuf.ListValue;
import com.google.protobuf.Struct;
import com.google.protobuf.Value;
import java.io.IOException;

public class CreateEventThreatDetectionCustomModule {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "global";
    createEventThreatDetectionCustomModule(projectId, locationId);
  }

  public static void createEventThreatDetectionCustomModule(String projectId, String locationId)
      throws IOException {
    try (SecurityCenterManagementClient client = SecurityCenterManagementClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      // Event Threat Detection custom modules require a severity setting within metadata
      Struct metadata =
          Struct.newBuilder()
              .putFields("severity", Value.newBuilder().setStringValue("LOW").build())
              .build();

      Struct config =
          Struct.newBuilder()
              .putFields("metadata", Value.newBuilder().setStructValue(metadata).build())
              .putFields(
                  "ips",
                  Value.newBuilder()
                      .setListValue(
                          ListValue.newBuilder()
                              .addValues(Value.newBuilder().setStringValue("192.0.2.1").build())
                              .build())
                      .build())
              .build();

      EventThreatDetectionCustomModule eventThreatDetectionCustomModule =
          EventThreatDetectionCustomModule.newBuilder()
              .setDisplayName("example-custom-module")
              .setEnablementState(EventThreatDetectionCustomModule.EnablementState.ENABLED)
              .setType("CONFIGURABLE_BAD_IP")
              .setConfig(config)
              .build();

      EventThreatDetectionCustomModule response =
          client.createEventThreatDetectionCustomModule(parent, eventThreatDetectionCustomModule);

      System.out.println("Created Event Threat Detection custom module: " + response.getName());
    } catch (ApiException e) {
      System.err.println(
          "Error: CreateEventThreatDetectionCustomModule request failed for project "
              + projectId
              + " in location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END securitycentermanagement_v1_securitycentermanagement_eventthreatdetectioncustommodule_create]