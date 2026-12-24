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

// [START parametermanager_v1_parametermanager_parameterversion_delete]
'use strict';

const {ParameterManagerClient} = require('@google-cloud/parametermanager');
const {status} = require('@grpc/grpc-js');

/**
 * Delete a ParameterVersion resource from Parameter Manager.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} parameterId - ID of the Parameter (for example, 'example-parameter-id')
 * @param {string} parameterVersionId - ID of the ParameterVersion to delete (for example, 'v1'). Caller-chosen identifier. Do not use version aliases (for example, 'latest') when deleting a parameter version.
 */
async function deleteParameterVersion(projectId, locationId, parameterId, parameterVersionId) {
  const clientOptions =
    locationId && locationId !== 'global'
      ? {apiEndpoint: `parametermanager.${locationId}.rep.googleapis.com`}
      : {};
  const client = new ParameterManagerClient(clientOptions);

  try {
    const name = `projects/${projectId}/locations/${locationId}/parameters/${parameterId}/versions/${parameterVersionId}`;
    await client.deleteParameterVersion({name});
    console.log(`Deleted parameter version: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: parameter version not found (project_id=${projectId}, location=${locationId}, parameter_id=${parameterId}, parameter_version_id=${parameterVersionId}): ${err.message}`
      );
    } else {
      console.error(
        `error: failed to delete parameter version (project_id=${projectId}, location=${locationId}, parameter_id=${parameterId}, parameter_version_id=${parameterVersionId}): ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { deleteParameterVersion };
// [END parametermanager_v1_parametermanager_parameterversion_delete]