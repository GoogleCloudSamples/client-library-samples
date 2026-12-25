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

// [START apihub_v1_apihub_spec_create]
'use strict';

const {ApiHubClient} = require('@google-cloud/apihub');

const client = new ApiHubClient();

/**
 * Creates a spec in an API Hub version.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1').
 * @param {string} apiId - ID of the Api (for example, 'example-api-id').
 * @param {string} versionId - ID of the Version (for example, 'example-version-id').
 * @param {string} [specId] - Optional ID for the spec that becomes the final component of the spec resource name.
 */
async function createSpec(projectId, locationId, apiId, versionId, specId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/apis/${apiId}/versions/${versionId}`;

    const specType = {
      enumValues: {
        values: [
          {
            id: 'openapi',
          },
        ],
      },
    };

    const specContents = {
      contents: Buffer.from(
        '{"openapi": "3.0.0", "info": {"title": "Example API", "version": "1.0.0"}, "paths": {}}'
      ),
      mimeType: 'application/json',
    };

    const spec = {
      displayName: 'Example Spec',
      specType,
      contents: specContents,
    };

    const request = {
      parent,
      spec,
      ...(specId ? {specId} : {}),
    };

    const [response] = await client.createSpec(request);
    console.log(`Resource ID: ${response.name}`);
    console.log(`Display Name: ${response.displayName}`);
    if (response.createTime && response.createTime.seconds) {
      const creationDate = new Date(
        Number(response.createTime.seconds) * 1000
      ).toISOString();
      console.log(`Creation Date: ${creationDate}`);
    }
    const specTypeId =
      response.specType &&
      response.specType.enumValues &&
      response.specType.enumValues.values &&
      response.specType.enumValues.values[0] &&
      response.specType.enumValues.values[0].id;
    if (specTypeId) {
      console.log(`Spec Type: ${specTypeId}`);
    }
  } catch (err) {
    console.error(
      `error: createSpec failed for projectId=${projectId} locationId=${locationId} apiId=${apiId} versionId=${versionId} specId=${specId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { createSpec };
// [END apihub_v1_apihub_spec_create]