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

// [START discoveryengine_v1beta_aclconfigservice_aclconfig_update]

const {AclConfigServiceClient} = require('@google-cloud/discoveryengine');
const {status} = require('@grpc/grpc-js');

const client = new AclConfigServiceClient();

/**
 * Updates the Access Control List (ACL) configuration for a project and location.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The location ID, such as 'global'.
 */
async function updateAclConfig(projectId, locationId) {
  const name = `projects/${projectId}/locations/${locationId}/aclConfig`;

  try {
    // Retrieve current configuration to perform a full-replacement update
    const [currentConfig] = await client.getAclConfig({name});

    const idpConfig = {
      ...currentConfig.idpConfig,
      idpType: 'GSUITE',
    };

    const aclConfig = {
      ...currentConfig,
      name,
      idpConfig,
    };

    const [response] = await client.updateAclConfig({aclConfig});
    console.log(`Updated ACL configuration: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `Error: Check the request parameters and field values: ${err.message}`
      );
    } else {
      console.error(
        `Error: UpdateAclConfig request failed for ACL config ${name} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END discoveryengine_v1beta_aclconfigservice_aclconfig_update]

module.exports = { updateAclConfig };