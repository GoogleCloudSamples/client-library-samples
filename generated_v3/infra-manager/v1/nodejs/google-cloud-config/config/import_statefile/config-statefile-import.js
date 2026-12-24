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

// [START infra-manager_v1_config_import_statefile]
'use strict';

const {ConfigClient} = require('@google-cloud/config');
const {status} = require('@grpc/grpc-js');

const client = new ConfigClient();

/**
 * Imports a Terraform state file into a locked Infrastructure Manager deployment.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the deployment is located (for example, 'us-central1').
 * @param {string} deploymentId - Caller-specified ID of the deployment to import the state file into (for example, 'example-deployment').
 * @param {string} lockId - Server-generated lock ID of the deployment lock to verify that the caller previously locked the deployment.
 */
async function importStatefile(projectId, locationId, deploymentId, lockId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/deployments/${deploymentId}`;

    const request = {
      parent,
      lockId,
      skipDraft: true,
    };

    const [response] = await client.importStatefile(request);
    console.log(`Signed Cloud Storage URI for state file upload: ${response.signedUri}`);
  } catch (err) {
    if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: Lock ID validation or precondition check failed for project=${projectId}, location=${locationId}, deployment=${deploymentId}, lockId=${lockId}: ${err.message}`);
    } else if (err.code === status.NOT_FOUND) {
      console.error(`error: Deployment not found for project=${projectId}, location=${locationId}, deployment=${deploymentId}, lockId=${lockId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied for project=${projectId}, location=${locationId}, deployment=${deploymentId}, lockId=${lockId}: ${err.message}`);
    } else {
      console.error(`error: State file import request failed for project=${projectId}, location=${locationId}, deployment=${deploymentId}, lockId=${lockId} with error code ${err.code}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { importStatefile };
// [END infra-manager_v1_config_import_statefile]