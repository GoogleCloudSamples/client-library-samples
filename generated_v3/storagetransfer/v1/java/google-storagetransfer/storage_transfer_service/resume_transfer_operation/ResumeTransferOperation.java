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

// [START storagetransfer_proto_storagetransferservice_resume_transfer_operation]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.storagetransfer.v1.proto.StorageTransferServiceClient;
import com.google.storagetransfer.v1.proto.TransferProto.ResumeTransferOperationRequest;

public class ResumeTransferOperation {

  public static void main(String[] args) throws Exception {
    String transferOperationId = "example-transfer_operation_id";
    resumeTransferOperation(transferOperationId);
  }

  public static void resumeTransferOperation(String transferOperationId) throws Exception {
    try (StorageTransferServiceClient client = StorageTransferServiceClient.create()) {
      String name = "transferOperations/" + transferOperationId;
      ResumeTransferOperationRequest request =
          ResumeTransferOperationRequest.newBuilder().setName(name).build();

      client.resumeTransferOperation(request);
      System.out.println("Resumed transfer operation: " + name);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: ResumeTransferOperation request failed for operation "
              + transferOperationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END storagetransfer_proto_storagetransferservice_resume_transfer_operation]