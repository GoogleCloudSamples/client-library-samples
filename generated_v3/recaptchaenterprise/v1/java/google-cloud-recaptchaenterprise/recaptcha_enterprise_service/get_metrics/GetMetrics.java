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

package com.google.cloud.recaptchaenterprise.v1;

// [START recaptchaenterprise_v1_recaptchaenterpriseservice_metrics_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.recaptchaenterprise.v1.RecaptchaEnterpriseServiceClient;
import com.google.recaptchaenterprise.v1.GetMetricsRequest;
import com.google.recaptchaenterprise.v1.Metrics;
import java.io.IOException;

public class GetMetrics {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String keyId = "example-key-id";
    getMetrics(projectId, keyId);
  }

  public static void getMetrics(String projectId, String keyId) throws Exception {
    // Initialize client that sends requests. The client can be reused for multiple requests.
    try (RecaptchaEnterpriseServiceClient client = RecaptchaEnterpriseServiceClient.create()) {
      String name = String.format("projects/%s/keys/%s/metrics", projectId, keyId);

      GetMetricsRequest request = GetMetricsRequest.newBuilder().setName(name).build();

      Metrics response = client.getMetrics(request);

      System.out.println("Retrieved metrics: " + response.getName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the key exists and the key ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: GetMetrics request failed for key "
              + keyId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END recaptchaenterprise_v1_recaptchaenterpriseservice_metrics_get]