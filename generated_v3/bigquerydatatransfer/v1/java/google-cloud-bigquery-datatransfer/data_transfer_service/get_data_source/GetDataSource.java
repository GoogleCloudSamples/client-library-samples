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

package com.google.cloud.bigquery.datatransfer.v1;

// [START bigquerydatatransfer_v1_datatransferservice_datasource_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.bigquery.datatransfer.v1.DataSource;
import com.google.cloud.bigquery.datatransfer.v1.DataTransferServiceClient;
import com.google.cloud.bigquery.datatransfer.v1.GetDataSourceRequest;
import java.io.IOException;

public class GetDataSource {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String dataSourceId = "example-data-source-id";
    String locationId = "example-location-id";
    getDataSource(projectId, dataSourceId, locationId);
  }

  public static void getDataSource(String projectId, String dataSourceId, String locationId)
      throws Exception {
    try (DataTransferServiceClient client = DataTransferServiceClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/dataSources/%s", projectId, locationId, dataSourceId);

      GetDataSourceRequest request = GetDataSourceRequest.newBuilder().setName(name).build();

      DataSource dataSource = client.getDataSource(request);
      System.out.println("Data source retrieved: " + dataSource.getName());
      System.out.println("Display name: " + dataSource.getDisplayName());
      System.out.println("Description: " + dataSource.getDescription());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: GetDataSource request failed for data source %s in project %s and location"
                  + " %s: %s",
              dataSourceId, projectId, locationId, e.getMessage()));
    }
  }
}
// [END bigquerydatatransfer_v1_datatransferservice_datasource_get]