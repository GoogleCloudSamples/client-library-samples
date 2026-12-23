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

// [START storagetransfer_proto_storagetransferservice_transferjob_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.storagetransfer.v1.proto.StorageTransferServiceClient;
import com.google.storagetransfer.v1.proto.TransferProto.GetTransferJobRequest;
import com.google.storagetransfer.v1.proto.TransferTypes.TransferJob;
import java.io.IOException;

public class GetTransferJob {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String transferJobId = "example-transfer_job_id";
    getTransferJob(projectId, transferJobId);
  }

  public static void getTransferJob(String projectId, String transferJobId) throws Exception {
    try (StorageTransferServiceClient client = StorageTransferServiceClient.create()) {
      String jobName = "transferJobs/" + transferJobId;

      GetTransferJobRequest request =
          GetTransferJobRequest.newBuilder()
              .setJobName(jobName)
              .setProjectId(projectId)
              .build();

      TransferJob response = client.getTransferJob(request);
      System.out.println("Retrieved transfer job: " + response.getName());
      System.out.println("Status: " + response.getStatus());
      System.out.println("Description: " + response.getDescription());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the transfer job exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: GetTransferJob request failed for transfer job "
              + transferJobId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: StorageTransferServiceClient creation failed in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END storagetransfer_proto_storagetransferservice_transferjob_get]