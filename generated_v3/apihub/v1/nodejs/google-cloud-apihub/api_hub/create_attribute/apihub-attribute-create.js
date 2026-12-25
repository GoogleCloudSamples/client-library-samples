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

// [START apihub_v1_apihub_attribute_create]
'use strict';

const {ApiHubClient} = require('@google-cloud/apihub');

/**
 * Creates a user-defined attribute in API Hub.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1').
 * @param {string} attributeId - The ID to use for the attribute, representing the final component of the attribute resource name.
 */
async function createAttribute(projectId, locationId, attributeId) {
  const client = new ApiHubClient();

  const attribute = {
    displayName: 'Sample Attribute',
    scope: 'API',
    dataType: 'STRING',
  };
  const parent = `projects/${projectId}/locations/${locationId}`;

  const request = {
    parent,
    attributeId,
    attribute,
  };

  try {
    const [response] = await client.createAttribute(request);
    console.log(`Created attribute: ${response.name}`);
    console.log(`Display name: ${response.displayName}`);
    if (response.createTime && response.createTime.seconds) {
      console.log(
        `Creation date: ${new Date(Number(response.createTime.seconds) * 1000).toISOString()}`
      );
    }
    console.log(`Data type: ${response.dataType}`);
    console.log(`Scope: ${response.scope}`);
  } catch (err) {
    console.error(
      `error: createAttribute failed for project_id=${projectId} location=${locationId} attribute_id=${attributeId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = {createAttribute};
// [END apihub_v1_apihub_attribute_create]