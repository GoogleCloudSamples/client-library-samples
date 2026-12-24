/**
 * Copyright 2026 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

'use strict';

// [START storagetransfer_v1_storagetransferservice_transferjob_update]

const {StorageTransferServiceClient} = require('@google-cloud/storage-transfer');
const {status} = require('@grpc/grpc-js');

const client = new StorageTransferServiceClient();

/**
 * Use the updateTransferJob method
 *
 * @param {string} projectId - The ID of the Google Cloud project that owns the transfer job.
 * @param {string} transferJobId - The ID of the transfer job to update, either caller-specified during creation or server-generated (obtained from a create, get, or list response).
 */
async function updateTransferJob(projectId, transferJobId) {
  try {
    // Only mutable fields targeted by the update mask are specified
    const transferJob = {
      description: 'Updated transfer job description',
    };
    const jobName = `transferJobs/${transferJobId}`;
    const updateMask = {
      paths: ['description'],
    };

    const [response] = await client.updateTransferJob({
      projectId,
      jobName,
      transferJob,
      updateTransferJobFieldMask: updateMask,
    });

    console.log(`Updated transfer job: ${response.name}`);
    console.log(`Description: ${response.description}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the transfer job exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: UpdateTransferJob failed for job ${transferJobId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END storagetransfer_v1_storagetransferservice_transferjob_update]

module.exports = { updateTransferJob };