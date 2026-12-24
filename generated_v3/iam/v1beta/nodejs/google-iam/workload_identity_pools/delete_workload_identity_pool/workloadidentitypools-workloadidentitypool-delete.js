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

// [START iam_v1beta_workloadidentitypools_workloadidentitypool_delete]
'use strict';

const {WorkloadIdentityPoolsClient} = require('@google-cloud/iam').v1beta;
const {status} = require('@grpc/grpc-js');

const client = new WorkloadIdentityPoolsClient();

/**
 * Use the deleteWorkloadIdentityPool method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The location for the workload identity pool. Only 'global' is supported.
 * @param {string} workloadIdentityPoolId - The caller-chosen ID of the workload identity pool to delete (4-32 characters, matching [a-z0-9-], cannot begin with 'gcp-').
 */
async function deleteWorkloadIdentityPool(projectId, locationId, workloadIdentityPoolId) {
  const name = `projects/${projectId}/locations/${locationId}/workloadIdentityPools/${workloadIdentityPoolId}`;

  try {
    // DeleteWorkloadIdentityPool returns a long-running operation
    const [operation] = await client.deleteWorkloadIdentityPool({name});
    const [response] = await operation.promise();

    console.log(`Deleted workload identity pool: ${response.name || name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: workload identity pool not found (project=${projectId}, location=${locationId}, workloadIdentityPoolId=${workloadIdentityPoolId}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: operation failed precondition (project=${projectId}, location=${locationId}, workloadIdentityPoolId=${workloadIdentityPoolId}): ${err.message}`);
    } else {
      console.error(`error: failed to delete workload identity pool (project=${projectId}, location=${locationId}, workloadIdentityPoolId=${workloadIdentityPoolId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteWorkloadIdentityPool };
// [END iam_v1beta_workloadidentitypools_workloadidentitypool_delete]