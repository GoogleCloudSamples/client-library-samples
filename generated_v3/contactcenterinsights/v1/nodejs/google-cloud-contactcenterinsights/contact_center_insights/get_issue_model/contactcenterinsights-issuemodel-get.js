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

// [START contactcenterinsights_v1_contactcenterinsights_issuemodel_get]
'use strict';

const {ContactCenterInsightsClient} = require('@google-cloud/contact-center-insights');
const {status} = require('@grpc/grpc-js');

const client = new ContactCenterInsightsClient();

/**
 * Retrieves an issue model from Contact Center Insights.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location ID (for example, 'us-central1').
 * @param {string} issueModelId - The server-generated ID of the issue model.
 */
async function getIssueModel(projectId, locationId, issueModelId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/issueModels/${issueModelId}`;
    const request = {
      name,
    };

    const [issueModel] = await client.getIssueModel(request);

    console.log(`Issue model name: ${issueModel.name}`);
    console.log(`Display name: ${issueModel.displayName}`);
    console.log(`State: ${issueModel.state}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Issue model not found (projectId=${projectId}, locationId=${locationId}, issueModelId=${issueModelId}): ${err.message}`);
    } else {
      console.error(`error: API request failed (projectId=${projectId}, locationId=${locationId}, issueModelId=${issueModelId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getIssueModel };
// [END contactcenterinsights_v1_contactcenterinsights_issuemodel_get]