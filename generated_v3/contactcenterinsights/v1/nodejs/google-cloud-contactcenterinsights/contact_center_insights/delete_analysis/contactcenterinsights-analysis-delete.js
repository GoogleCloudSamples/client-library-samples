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

// [START contactcenterinsights_v1_contactcenterinsights_analysis_delete]
'use strict';

const {ContactCenterInsightsClient} = require('@google-cloud/contact-center-insights');
const {status} = require('@grpc/grpc-js');

const client = new ContactCenterInsightsClient();

/**
 * Deletes an analysis from a conversation.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the resources are located.
 * @param {string} conversationId - The ID of the parent conversation.
 * @param {string} analysisId - The ID of the analysis to delete.
 */
async function deleteAnalysis(projectId, locationId, conversationId, analysisId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/conversations/${conversationId}/analyses/${analysisId}`;
    const request = {
      name,
    };

    await client.deleteAnalysis(request);
    console.log(`Deleted analysis: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Analysis resource not found: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied: ${err.message}`);
    } else {
      console.error(`API error: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteAnalysis };
// [END contactcenterinsights_v1_contactcenterinsights_analysis_delete]