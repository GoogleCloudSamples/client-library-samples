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

package com.google.cloud.migrationcenter.v1;

// [START migrationcenter_v1_migrationcenter_aggregate_assets_values]
import com.google.cloud.migrationcenter.v1.AggregateAssetsValuesRequest;
import com.google.cloud.migrationcenter.v1.AggregateAssetsValuesResponse;
import com.google.cloud.migrationcenter.v1.Aggregation;
import com.google.cloud.migrationcenter.v1.AggregationResult;
import com.google.cloud.migrationcenter.v1.LocationName;
import com.google.cloud.migrationcenter.v1.MigrationCenterClient;
import com.google.cloud.migrationcenter.v1.MigrationCenterSettings;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

public class AggregateAssetsValues {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    aggregateAssetsValues(projectId, locationId);
  }

  /** Aggregates asset values for a project and location using a sum aggregation. */
  public static void aggregateAssetsValues(String projectId, String locationId) throws IOException {
    try (MigrationCenterClient client =
        MigrationCenterClient.create(MigrationCenterSettings.newHttpJsonBuilder().build())) {
      String parent = LocationName.format(projectId, locationId);
      List<Aggregation> aggregations =
          Collections.singletonList(
              Aggregation.newBuilder()
                  .setField("machine_details.core_count")
                  .setSum(Aggregation.Sum.getDefaultInstance())
                  .build());

      AggregateAssetsValuesRequest request =
          AggregateAssetsValuesRequest.newBuilder()
              .setParent(parent)
              .addAllAggregations(aggregations)
              .build();

      AggregateAssetsValuesResponse response = client.aggregateAssetsValues(request);
      System.out.printf("Aggregation results count: %d%n", response.getResultsCount());
      for (AggregationResult result : response.getResultsList()) {
        System.out.printf("Aggregation result: %s%n", result);
      }
    }
  }
}
// [END migrationcenter_v1_migrationcenter_aggregate_assets_values]