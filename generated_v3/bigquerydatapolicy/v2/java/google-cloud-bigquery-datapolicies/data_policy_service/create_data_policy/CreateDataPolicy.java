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

package com.google.cloud.bigquerydatapolicy.v2;

// [START bigquerydatapolicy_v2_datapolicyservice_datapolicy_create]
import com.google.cloud.bigquery.datapolicies.v2.CreateDataPolicyRequest;
import com.google.cloud.bigquery.datapolicies.v2.DataMaskingPolicy;
import com.google.cloud.bigquery.datapolicies.v2.DataPolicy;
import com.google.cloud.bigquery.datapolicies.v2.DataPolicyServiceClient;
import java.io.IOException;

public class CreateDataPolicy {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String dataPolicyId = "example-data-policy-id";
    createDataPolicy(projectId, locationId, dataPolicyId);
  }

  public static void createDataPolicy(String projectId, String locationId, String dataPolicyId)
      throws IOException {
    try (DataPolicyServiceClient client = DataPolicyServiceClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      DataPolicy dataPolicy =
          DataPolicy.newBuilder()
              .setDataPolicyType(DataPolicy.DataPolicyType.DATA_MASKING_POLICY)
              .setDataMaskingPolicy(
                  DataMaskingPolicy.newBuilder()
                      .setPredefinedExpression(
                          DataMaskingPolicy.PredefinedExpression.DEFAULT_MASKING_VALUE)
                      .build())
              .build();

      CreateDataPolicyRequest request =
          CreateDataPolicyRequest.newBuilder()
              .setParent(parent)
              .setDataPolicy(dataPolicy)
              .setDataPolicyId(dataPolicyId)
              .build();

      DataPolicy response = client.createDataPolicy(request);
      System.out.println("Created data policy: " + response.getName());
    }
  }
}
// [END bigquerydatapolicy_v2_datapolicyservice_datapolicy_create]