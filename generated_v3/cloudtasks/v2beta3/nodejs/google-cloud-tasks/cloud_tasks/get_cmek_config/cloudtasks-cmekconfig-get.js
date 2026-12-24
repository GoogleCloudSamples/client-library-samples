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

// [START cloudtasks_v2beta3_cloudtasks_cmekconfig_get]
'use strict';

const {CloudTasksClient} = require('@google-cloud/tasks').v2beta3;

const client = new CloudTasksClient({fallback: 'rest'});

/**
 * Retrieves the CMEK configuration for Cloud Tasks.
 *
 * @param {string} projectId The Google Cloud project ID.
 * @param {string} locationId The Google Cloud region hosting the CMEK configuration (for example, 'us-central1').
 */
async function getCmekConfig(projectId, locationId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/cmekConfig`;

    const [response] = await client.getCmekConfig({name});

    console.log(`CMEK configuration: ${response.name}`);
    console.log(`KMS key: ${response.kmsKey || 'None'}`);
  } catch (err) {
    console.error(`error: failed to get CMEK config for project ${projectId} in ${locationId}: ${err.message}`);
    throw err;
  }
}

module.exports = { getCmekConfig };
// [END cloudtasks_v2beta3_cloudtasks_cmekconfig_get]