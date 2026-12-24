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

package com.google.cloud.vectorsearch.v1beta;

// [START vectorsearch_v1beta_dataobjectsearchservice_aggregate_data_objects]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.vectorsearch.v1beta.AggregateDataObjectsRequest;
import com.google.cloud.vectorsearch.v1beta.AggregateDataObjectsResponse;
import com.google.cloud.vectorsearch.v1beta.AggregationMethod;
import com.google.cloud.vectorsearch.v1beta.DataObjectSearchServiceClient;
import java.io.IOException;

public class AggregateDataObjects {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String collectionId = "example-collection_id";
    aggregateDataObjects(projectId, locationId, collectionId);
  }

  public static void aggregateDataObjects(String projectId, String locationId, String collectionId)
      throws Exception {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (DataObjectSearchServiceClient client = DataObjectSearchServiceClient.create()) {
      String parent =
          String.format("projects/%s/locations/%s/collections/%s", projectId, locationId, collectionId);
      AggregationMethod aggregate = AggregationMethod.COUNT;

      AggregateDataObjectsRequest request =
          AggregateDataObjectsRequest.newBuilder()
              .setParent(parent)
              .setAggregate(aggregate)
              .build();

      AggregateDataObjectsResponse response = client.aggregateDataObjects(request);
      System.out.println("Data objects aggregated successfully: " + response);
    } catch (ApiException e) {
      System.err.println(
          "Error: AggregateDataObjects request failed for collection "
              + collectionId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END vectorsearch_v1beta_dataobjectsearchservice_aggregate_data_objects]