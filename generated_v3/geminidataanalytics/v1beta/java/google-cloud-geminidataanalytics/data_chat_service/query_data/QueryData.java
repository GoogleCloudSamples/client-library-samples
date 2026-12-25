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

package com.google.cloud.geminidataanalytics.v1beta;

// [START geminidataanalytics_v1beta_datachatservice_query_data]
import com.google.cloud.geminidataanalytics.v1beta.BigQueryTableReference;
import com.google.cloud.geminidataanalytics.v1beta.BigQueryTableReferences;
import com.google.cloud.geminidataanalytics.v1beta.DataChatServiceClient;
import com.google.cloud.geminidataanalytics.v1beta.DatasourceReferences;
import com.google.cloud.geminidataanalytics.v1beta.QueryDataContext;
import com.google.cloud.geminidataanalytics.v1beta.QueryDataRequest;
import com.google.cloud.geminidataanalytics.v1beta.QueryDataResponse;
import java.io.IOException;

public class QueryData {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    queryData(projectId, locationId);
  }

  public static void queryData(String projectId, String locationId) throws IOException {
    try (DataChatServiceClient client = DataChatServiceClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      String prompt = "What are the top 5 best selling products this month?";

      BigQueryTableReference tableReference =
          BigQueryTableReference.newBuilder()
              .setProjectId(projectId)
              .setDatasetId("example_dataset")
              .setTableId("example_table")
              .build();

      BigQueryTableReferences bqReferences =
          BigQueryTableReferences.newBuilder()
              .addTableReferences(tableReference)
              .build();

      DatasourceReferences datasourceReferences =
          DatasourceReferences.newBuilder()
              .setBq(bqReferences)
              .build();

      QueryDataContext context =
          QueryDataContext.newBuilder()
              .setDatasourceReferences(datasourceReferences)
              .build();

      QueryDataRequest request =
          QueryDataRequest.newBuilder()
              .setParent(parent)
              .setPrompt(prompt)
              .setContext(context)
              .build();

      QueryDataResponse response = client.queryData(request);
      System.out.println("Query response: " + response);
    }
  }
}
// [END geminidataanalytics_v1beta_datachatservice_query_data]