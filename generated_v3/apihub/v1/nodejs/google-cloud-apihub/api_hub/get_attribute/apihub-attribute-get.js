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

// [START apihub_v1_apihub_attribute_get]
'use strict';

const {ApiHubClient} = require('@google-cloud/apihub');

/**
 * Retrieves an attribute from Google Cloud API Hub.
 *
 * @param {string} projectId - Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} attributeId - ID of the attribute (for example, 'example-attribute-id')
 */
async function getAttribute(projectId, locationId, attributeId) {
  const client = new ApiHubClient();

  const name = `projects/${projectId}/locations/${locationId}/attributes/${attributeId}`;

  try {
    const [attribute] = await client.getAttribute({name});

    console.log(`Retrieved attribute: ${attribute.name}`);
    console.log(`Display name: ${attribute.displayName}`);
    console.log(`Data type: ${attribute.dataType}`);
  } catch (err) {
    console.error(
      `error: failed to get attribute ${attributeId} in project ${projectId} location ${locationId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = {getAttribute};
// [END apihub_v1_apihub_attribute_get]