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

// [START contactcenterinsights_v1_contactcenterinsights_issue_update]
'use strict';

const {ContactCenterInsightsClient} = require('@google-cloud/contact-center-insights');

/**
 * Updates the display name of an existing Contact Center AI Insights issue.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region ID (for example, 'us-central1').
 * @param {string} issueModelId - The server-generated ID of the parent issue model (for example, from ListIssueModels).
 * @param {string} issueId - The server-generated ID of the issue to update (for example, from ListIssues).
 */
async function updateIssue(projectId, locationId, issueModelId, issueId) {
  const clientOptions =
    locationId && locationId !== 'us-central1' && locationId !== 'global'
      ? {apiEndpoint: `${locationId}-contactcenterinsights.googleapis.com`}
      : {};
  const client = new ContactCenterInsightsClient(clientOptions);

  try {
    const issue = {
      name: `projects/${projectId}/locations/${locationId}/issueModels/${issueModelId}/issues/${issueId}`,
      displayName: 'Updated Issue Display Name',
    };
    const updateMask = {
      paths: ['display_name'],
    };

    const [response] = await client.updateIssue({
      issue,
      updateMask,
    });

    console.log(`Issue Name: ${response.name}`);
    console.log(`Display Name: ${response.displayName}`);
    if (response.createTime && response.createTime.seconds) {
      console.log(
        `Creation Date: ${new Date(Number(response.createTime.seconds) * 1000).toISOString()}`
      );
    }
    if (response.updateTime && response.updateTime.seconds) {
      console.log(
        `Update Time: ${new Date(Number(response.updateTime.seconds) * 1000).toISOString()}`
      );
    }
  } catch (err) {
    console.error(
      `error: updateIssue failed for project=${projectId}, location=${locationId}, issueModel=${issueModelId}, issue=${issueId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { updateIssue };
// [END contactcenterinsights_v1_contactcenterinsights_issue_update]