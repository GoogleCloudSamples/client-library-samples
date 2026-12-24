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

package com.google.cloud.parametermanager.v1;

// [START parametermanager_v1_parametermanager_parameterversions_list]
import com.google.cloud.parametermanager.v1.ParameterManagerClient;
import com.google.cloud.parametermanager.v1.ParameterManagerSettings;
import com.google.cloud.parametermanager.v1.ParameterName;
import com.google.cloud.parametermanager.v1.ParameterVersion;

public class ListParameterVersions {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    String parameterId = "example-parameter-id";
    listParameterVersions(projectId, locationId, parameterId);
  }

  /**
   * Lists all versions of a Parameter Manager parameter in the specified project and location.
   */
  public static void listParameterVersions(String projectId, String locationId, String parameterId)
      throws Exception {
    ParameterManagerSettings settings =
        "global".equals(locationId)
            ? ParameterManagerSettings.newBuilder().setEndpoint("parametermanager.googleapis.com:443").build()
            : ParameterManagerSettings.newBuilder().setEndpoint(String.format("parametermanager.%s.rep.googleapis.com:443", locationId)).build();

    // Initialize client that manages Parameter Manager operations.
    try (ParameterManagerClient client = ParameterManagerClient.create(settings)) {
      String parent = ParameterName.of(projectId, locationId, parameterId).toString();

      // Iterate through all versions of the specified parameter.
      for (ParameterVersion version : client.listParameterVersions(parent).iterateAll()) {
        System.out.println("Parameter version: " + version.getName());
      }
    }
  }
}
// [END parametermanager_v1_parametermanager_parameterversions_list]