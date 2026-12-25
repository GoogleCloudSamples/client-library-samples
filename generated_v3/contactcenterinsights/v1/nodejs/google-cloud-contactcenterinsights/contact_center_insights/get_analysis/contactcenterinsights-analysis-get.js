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

// [START contactcenterinsights_v1_contactcenterinsights_analysis_get]
'use strict';

const {ContactCenterInsightsClient} = require('@google-cloud/contact-center-insights');

const client = new ContactCenterInsightsClient();

/**
 * Use the getAnalysis method to retrieve a conversation analysis.
 *
 * @param {string} projectId - The Google Cloud Project ID.
 * @param {string} locationId - The Google Cloud region where the resources are located.
 * @param {string} conversationId - The ID of the conversation.
 * @param {string} analysisId - The ID of the analysis.
 */
async function getAnalysis(projectId, locationId, conversationId, analysisId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/conversations/${conversationId}/analyses/${analysisId}`;

    const request = {
      name,
    };

    const [analysis] = await client.getAnalysis(request);

    console.log(`Analysis name: ${analysis.name}`);
    if (analysis.createTime) {
      console.log(`Create time: ${JSON.stringify(analysis.createTime)}`);
    }
  } catch (err) {
    console.error(
      `error: failed to retrieve analysis (projectId=${projectId}, locationId=${locationId}, conversationId=${conversationId}, analysisId=${analysisId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { getAnalysis };
// [END contactcenterinsights_v1_contactcenterinsights_analysis_get]