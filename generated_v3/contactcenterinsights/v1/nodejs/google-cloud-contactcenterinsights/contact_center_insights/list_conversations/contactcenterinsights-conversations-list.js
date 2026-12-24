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

// [START contactcenterinsights_v1_contactcenterinsights_conversations_list]
'use strict';

const {ContactCenterInsightsClient} = require('@google-cloud/contact-center-insights');

const client = new ContactCenterInsightsClient();

/**
 * Lists conversations in a specified project and location.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID, for example, 'us-central1'.
 */
async function listConversations(projectId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const request = {
      parent,
    };

    const [conversations] = await client.listConversations(request);

    for (const conversation of conversations) {
      console.log(`Conversation name: ${conversation.name}`);
      console.log(`  Language code: ${conversation.languageCode}`);
      console.log(`  Medium: ${conversation.medium}`);
    }
  } catch (err) {
    console.error(
      `error: failed to list conversations (projectId=${projectId}, locationId=${locationId}, code=${err.code}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { listConversations };
// [END contactcenterinsights_v1_contactcenterinsights_conversations_list]