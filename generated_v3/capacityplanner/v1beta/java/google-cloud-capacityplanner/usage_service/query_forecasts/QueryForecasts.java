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

package com.google.cloud.capacityplanner.v1beta;

// [START capacityplanner_v1beta_usageservice_query_forecasts]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.capacityplanner.v1beta.Forecast;
import com.google.cloud.capacityplanner.v1beta.QueryForecastsRequest;
import com.google.cloud.capacityplanner.v1beta.QueryForecastsResponse;
import com.google.cloud.capacityplanner.v1beta.UsageServiceClient;
import java.io.IOException;

public class QueryForecasts {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    queryForecasts(projectId, locationId);
  }

  public static void queryForecasts(String projectId, String locationId) throws IOException {
    try (UsageServiceClient client = UsageServiceClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      String cloudResourceType = "gce-vcpus";

      QueryForecastsRequest request =
          QueryForecastsRequest.newBuilder()
              .setParent(parent)
              .setCloudResourceType(cloudResourceType)
              .build();

      QueryForecastsResponse response = client.queryForecasts(request);
      for (Forecast forecast : response.getForecastsList()) {
        System.out.println("Forecast: " + forecast.getName());
      }
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: QueryForecasts request failed for location %s in project %s: %s",
              locationId, projectId, e.getMessage()));
    }
  }
}
// [END capacityplanner_v1beta_usageservice_query_forecasts]