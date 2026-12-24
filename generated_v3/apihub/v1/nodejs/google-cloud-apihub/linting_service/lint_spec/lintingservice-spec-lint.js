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

// [START apihub_v1_lintingservice_lint_spec]
'use strict';

const {LintingServiceClient} = require('@google-cloud/apihub');

const client = new LintingServiceClient();

/**
 * Lints a spec in API Hub.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID (for example, 'us-central1').
 * @param {string} apiId - The ID of the API (for example, 'example-api').
 * @param {string} versionId - The ID of the API version (for example, 'example-v1').
 * @param {string} specId - The ID of the spec to be linted (for example, 'example-spec').
 */
async function lintSpec(projectId, locationId, apiId, versionId, specId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/apis/${apiId}/versions/${versionId}/specs/${specId}`;

    const request = {
      name,
    };

    await client.lintSpec(request);
    console.log(`Successfully initiated linting for spec: ${name}`);
  } catch (err) {
    console.error(
      `error: Failed to lint spec (projectId=${projectId}, locationId=${locationId}, apiId=${apiId}, versionId=${versionId}, specId=${specId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { lintSpec };
// [END apihub_v1_lintingservice_lint_spec]