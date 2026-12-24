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

// [START storagetransfer_proto_storagetransferservice_transferjob_update]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.protobuf.FieldMask;
import com.google.storagetransfer.v1.proto.StorageTransferServiceClient;
import com.google.storagetransfer.v1.proto.TransferProto.UpdateTransferJobRequest;
import com.google.storagetransfer.v1.proto.TransferTypes.TransferJob;
import java.io.IOException;

public class UpdateTransferJob {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String jobId = "example-job-id";
    updateTransferJob(projectId, jobId);
  }

  public static void updateTransferJob(String projectId, String jobId) throws Exception {
    try (StorageTransferServiceClient client = StorageTransferServiceClient.create()) {
      // The resource name must follow the format 'transferJobs/<job_id>'
      String jobName = "transferJobs/" + jobId;

      // Include only fields targeted by the update mask to avoid INVALID_ARGUMENT errors
      TransferJob transferJob =
          TransferJob.newBuilder().setDescription("Updated transfer job description").build();

      FieldMask updateTransferJobFieldMask =
          FieldMask.newBuilder().addPaths("description").build();

      UpdateTransferJobRequest request =
          UpdateTransferJobRequest.newBuilder()
              .setJobName(jobName)
              .setProjectId(projectId)
              .setTransferJob(transferJob)
              .setUpdateTransferJobFieldMask(updateTransferJobFieldMask)
              .build();

      TransferJob response = client.updateTransferJob(request);
      System.out.println("Updated transfer job: " + response.getName());
      System.out.println("Updated description: " + response.getDescription());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: UpdateTransferJob request failed for job "
              + jobId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END storagetransfer_proto_storagetransferservice_transferjob_update]