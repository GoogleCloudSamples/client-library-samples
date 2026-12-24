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

package com.google.cloud.apptopology.v1;

// [START apptopology_v1_apptopology_schema_get]
import com.google.cloud.apptopology.v1.AppTopologyClient;
import com.google.cloud.apptopology.v1.GetSchemaRequest;
import com.google.cloud.apptopology.v1.Schema;
import java.io.IOException;

public class GetSchema {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    // The App Topology service currently supports only the global location.
    String locationId = "global";
    String domainId = "example-domain-id";
    getSchema(projectId, locationId, domainId);
  }

  public static void getSchema(String projectId, String locationId, String domainId)
      throws IOException {
    try (AppTopologyClient client = AppTopologyClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/domains/%s/schema", projectId, locationId, domainId);
      GetSchemaRequest request = GetSchemaRequest.newBuilder().setName(name).build();

      Schema response = client.getSchema(request);
      System.out.println("Retrieved schema: " + response.getName());
    }
  }
}
// [END apptopology_v1_apptopology_schema_get]