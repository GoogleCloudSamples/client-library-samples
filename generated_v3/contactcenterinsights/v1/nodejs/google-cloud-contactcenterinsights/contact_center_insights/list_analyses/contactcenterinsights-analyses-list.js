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

// [START contactcenterinsights_v1_contactcenterinsights_analyses_list]
'use strict';

const {ContactCenterInsightsClient} = require('@google-cloud/contact-center-insights');
const {status} = require('@grpc/grpc-js');

const client = new ContactCenterInsightsClient();

/**
 * Lists analyses for a Contact Center Insights conversation.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region ID (for example, 'us-central1').
 * @param {string} conversationId - The ID of the conversation.
 */
async function listAnalyses(projectId, locationId, conversationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/conversations/${conversationId}`;

    const request = {
      parent,
    };

    const [analyses] = await client.listAnalyses(request);

    console.log(`Retrieved ${analyses.length} analyses.`);
    for (const analysis of analyses) {
      console.log(`Analysis Name: ${analysis.name}`);
      if (analysis.createTime && analysis.createTime.seconds) {
        console.log(`Create Time: ${new Date(Number(analysis.createTime.seconds) * 1000).toISOString()}`);
      }
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Conversation not found (projectId=${projectId}, locationId=${locationId}, conversationId=${conversationId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied (projectId=${projectId}, locationId=${locationId}, conversationId=${conversationId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument provided (projectId=${projectId}, locationId=${locationId}, conversationId=${conversationId}): ${err.message}`);
    } else {
      console.error(`error: Failed to list analyses (projectId=${projectId}, locationId=${locationId}, conversationId=${conversationId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listAnalyses };
// [END contactcenterinsights_v1_contactcenterinsights_analyses_list]