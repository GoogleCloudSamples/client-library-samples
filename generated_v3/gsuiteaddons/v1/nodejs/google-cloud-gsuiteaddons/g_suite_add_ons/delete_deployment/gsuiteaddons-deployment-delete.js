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

// [START gsuiteaddons_v1_gsuiteaddons_deployment_delete]

const {GSuiteAddOnsClient} = require('@google-cloud/gsuiteaddons');
const {status} = require('@grpc/grpc-js');

const client = new GSuiteAddOnsClient();

/**
 * Use the deleteDeployment method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} deploymentId - The identifier of the deployment to delete.
 */
async function deleteDeployment(projectId, deploymentId) {
  try {
    const name = `projects/${projectId}/deployments/${deploymentId}`;

    await client.deleteDeployment({name});

    console.log(`Deleted deployment: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Verify that the deployment exists and that the deployment ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: DeleteDeployment request failed for deployment ${deploymentId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END gsuiteaddons_v1_gsuiteaddons_deployment_delete]

module.exports = { deleteDeployment };