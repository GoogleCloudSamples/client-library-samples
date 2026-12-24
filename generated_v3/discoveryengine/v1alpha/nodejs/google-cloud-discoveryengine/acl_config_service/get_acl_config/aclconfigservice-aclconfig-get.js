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

// [START discoveryengine_v1alpha_aclconfigservice_aclconfig_get]
'use strict';

const {AclConfigServiceClient} = require('@google-cloud/discoveryengine').v1alpha;
const {status} = require('@grpc/grpc-js');

const client = new AclConfigServiceClient();

/**
 * Retrieves the ACL configuration for the specified project and location.
 *
 * @param {string} projectId - The Google Cloud project ID or number.
 * @param {string} locationId - The location ID (for example, 'global').
 */
async function getAclConfig(projectId, locationId) {
  const name = `projects/${projectId}/locations/${locationId}/aclConfig`;

  try {
    const request = {
      name,
    };

    const [response] = await client.getAclConfig(request);
    console.log(`Retrieved ACL configuration: ${response.name}`);
    return response;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`ACL configuration not found: ${name}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied for resource: ${name}`);
    } else {
      console.error(`Error retrieving ACL configuration: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getAclConfig };
// [END discoveryengine_v1alpha_aclconfigservice_aclconfig_get]