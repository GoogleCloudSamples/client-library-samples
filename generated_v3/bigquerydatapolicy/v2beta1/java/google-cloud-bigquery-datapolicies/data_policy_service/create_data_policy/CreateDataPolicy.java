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

package com.google.cloud.bigquery.datapolicies.v2beta1;

// [START bigquerydatapolicy_v2beta1_datapolicyservice_datapolicy_create]
import com.google.api.gax.rpc.AlreadyExistsException;
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.bigquery.datapolicies.v2beta1.DataMaskingPolicy;
import com.google.cloud.bigquery.datapolicies.v2beta1.DataPolicy;
import com.google.cloud.bigquery.datapolicies.v2beta1.DataPolicyServiceClient;
import java.io.IOException;

public class CreateDataPolicy {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location-id";
    String dataPolicyId = "example-data-policy-id";
    String projectId = "example-project-id";
    createDataPolicy(locationId, dataPolicyId, projectId);
  }

  public static void createDataPolicy(String locationId, String dataPolicyId, String projectId)
      throws Exception {
    try (DataPolicyServiceClient client = DataPolicyServiceClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      DataPolicy dataPolicy =
          DataPolicy.newBuilder()
              .setDataPolicyType(DataPolicy.DataPolicyType.DATA_MASKING_POLICY)
              .setDataMaskingPolicy(
                  DataMaskingPolicy.newBuilder()
                      .setPredefinedExpression(DataMaskingPolicy.PredefinedExpression.SHA256)
                      .build())
              .build();

      DataPolicy response = client.createDataPolicy(parent, dataPolicy, dataPolicyId);
      System.out.println("Data policy created successfully: " + response.getName());
    } catch (AlreadyExistsException e) {
      System.err.println("Error: Verify that the data policy ID is unique: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: CreateDataPolicy request failed for data policy %s in location %s and project %s: %s",
              dataPolicyId, locationId, projectId, e.getMessage()));
    } catch (IOException e) {
      System.err.println(
          String.format(
              "Error: Failed to create DataPolicyServiceClient for project %s: %s",
              projectId, e.getMessage()));
    }
  }
}
// [END bigquerydatapolicy_v2beta1_datapolicyservice_datapolicy_create]