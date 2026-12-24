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

package com.google.storagetransfer.v1.proto;

// [START storagetransfer_proto_storagetransferservice_transferjobs_list]
import com.google.api.gax.rpc.ApiException;
import com.google.storagetransfer.v1.proto.StorageTransferServiceClient;
import com.google.storagetransfer.v1.proto.TransferProto.ListTransferJobsRequest;
import com.google.storagetransfer.v1.proto.TransferTypes.TransferJob;
import java.io.IOException;

public class ListTransferJobs {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    listTransferJobs(projectId);
  }

  public static void listTransferJobs(String projectId) throws Exception {
    try (StorageTransferServiceClient client = StorageTransferServiceClient.create()) {
      String filter = String.format("{\"projectId\":\"%s\"}", projectId);
      ListTransferJobsRequest request =
          ListTransferJobsRequest.newBuilder().setFilter(filter).build();

      for (TransferJob job : client.listTransferJobs(request).iterateAll()) {
        System.out.println("Found transfer job: " + job.getName());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListTransferJobs request failed for project " + projectId + ": " + e.getMessage());
    }
  }
}
// [END storagetransfer_proto_storagetransferservice_transferjobs_list]