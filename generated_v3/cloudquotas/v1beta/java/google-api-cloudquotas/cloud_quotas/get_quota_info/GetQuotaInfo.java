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

package com.google.cloud.cloudquotas.v1beta;

// [START cloudquotas_v1beta_cloudquotas_quotainfo_get]
import com.google.api.cloudquotas.v1beta.CloudQuotasClient;
import com.google.api.cloudquotas.v1beta.GetQuotaInfoRequest;
import com.google.api.cloudquotas.v1beta.QuotaInfo;
import java.io.IOException;

public class GetQuotaInfo {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String serviceId = "example-service-id";
    String quotaInfoId = "example-quota-info-id";
    getQuotaInfo(projectId, locationId, serviceId, quotaInfoId);
  }

  public static void getQuotaInfo(
      String projectId, String locationId, String serviceId, String quotaInfoId)
      throws IOException {
    try (CloudQuotasClient client = CloudQuotasClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/services/%s/quotaInfos/%s",
              projectId, locationId, serviceId, quotaInfoId);

      GetQuotaInfoRequest request = GetQuotaInfoRequest.newBuilder().setName(name).build();

      QuotaInfo response = client.getQuotaInfo(request);

      System.out.println("Quota Info Name: " + response.getName());
      System.out.println("Quota ID: " + response.getQuotaId());
      System.out.println("Metric: " + response.getMetric());
      System.out.println("Service: " + response.getService());
    }
  }
}
// [END cloudquotas_v1beta_cloudquotas_quotainfo_get]