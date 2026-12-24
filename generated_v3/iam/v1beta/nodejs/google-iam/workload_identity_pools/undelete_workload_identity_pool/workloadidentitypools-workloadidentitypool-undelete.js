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

// [START iam_v1beta_workloadidentitypools_undelete_workload_identity_pool]
'use strict';

const {WorkloadIdentityPoolsClient} = require('@google-cloud/iam').v1beta;
const {status} = require('@grpc/grpc-js');

const client = new WorkloadIdentityPoolsClient();

/**
 * Undeletes a soft-deleted workload identity pool.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The location of the workload identity pool. The service only supports 'global'.
 * @param {string} workloadIdentityPoolId - The ID of the workload identity pool to undelete.
 */
async function undeleteWorkloadIdentityPool(projectId, locationId, workloadIdentityPoolId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/workloadIdentityPools/${workloadIdentityPoolId}`;

    const [operation] = await client.undeleteWorkloadIdentityPool({
      name,
    });

    const [pool] = await operation.promise();

    console.log(`Undeleted workload identity pool: ${pool.name}`);
    console.log(`Pool state: ${pool.state}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Workload identity pool not found (project=${projectId}, location=${locationId}, pool=${workloadIdentityPoolId}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: Pool cannot be undeleted (project=${projectId}, location=${locationId}, pool=${workloadIdentityPoolId}): ${err.message}`);
    } else {
      console.error(`error: RPC failed with code ${err.code} (project=${projectId}, location=${locationId}, pool=${workloadIdentityPoolId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { undeleteWorkloadIdentityPool };
// [END iam_v1beta_workloadidentitypools_undelete_workload_identity_pool]