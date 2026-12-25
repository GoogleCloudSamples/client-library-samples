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

// [START dlp_v2_dlpservice_inspecttemplate_get]

const {DlpServiceClient} = require('@google-cloud/dlp');
const {status} = require('@grpc/grpc-js');

const client = new DlpServiceClient();

/**
 * Use the getInspectTemplate method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The processing location ID (for example, "global" or a regional location like "us-central1").
 * @param {string} inspectTemplateId - The identifier of the inspect template to retrieve.
 */
async function getInspectTemplate(projectId, locationId, inspectTemplateId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/inspectTemplates/${inspectTemplateId}`;
    const request = {
      name,
    };

    const [template] = await client.getInspectTemplate(request);

    console.log(`Template name: ${template.name}`);
    if (template.displayName) {
      console.log(`Display name: ${template.displayName}`);
    }
    if (template.description) {
      console.log(`Description: ${template.description}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the inspect template exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: GetInspectTemplate request failed for inspect template ${inspectTemplateId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END dlp_v2_dlpservice_inspecttemplate_get]

module.exports = { getInspectTemplate };