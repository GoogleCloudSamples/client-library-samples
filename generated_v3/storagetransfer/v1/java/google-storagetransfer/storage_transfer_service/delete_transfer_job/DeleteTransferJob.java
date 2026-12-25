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

// [START storagetransfer_proto_storagetransferservice_transferjob_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.storagetransfer.v1.proto.StorageTransferServiceClient;
import com.google.storagetransfer.v1.proto.TransferProto.DeleteTransferJobRequest;
import java.io.IOException;

public class DeleteTransferJob {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String transferJobId = "example-transfer-job-id";
    deleteTransferJob(projectId, transferJobId);
  }

  public static void deleteTransferJob(String projectId, String transferJobId) throws Exception {
    try (StorageTransferServiceClient client = StorageTransferServiceClient.create()) {
      String jobName = "transferJobs/" + transferJobId;

      DeleteTransferJobRequest request =
          DeleteTransferJobRequest.newBuilder()
              .setJobName(jobName)
              .setProjectId(projectId)
              .build();

      client.deleteTransferJob(request);
      System.out.println("Deleted transfer job: " + jobName);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the transfer job exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: DeleteTransferJob request failed for transfer job "
              + transferJobId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END storagetransfer_proto_storagetransferservice_transferjob_delete]