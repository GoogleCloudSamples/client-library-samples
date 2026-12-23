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

// [START contactcenterinsights_v1_contactcenterinsights_issue_get]
'use strict';

const {ContactCenterInsightsClient} = require('@google-cloud/contact-center-insights');
const {status} = require('@grpc/grpc-js');

/**
 * Retrieves an issue from an issue model.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID (for example, 'us-central1').
 * @param {string} issueModelId - The server-generated ID of the parent issue model.
 * @param {string} issueId - The server-generated ID of the issue to retrieve.
 */
async function getIssue(projectId, locationId, issueModelId, issueId) {
  try {
    // Contact Center Insights is a regional service; route requests to the regional endpoint.
    const client = new ContactCenterInsightsClient({
      apiEndpoint: `${locationId}-contactcenterinsights.googleapis.com`,
    });

    const name = client.issuePath(projectId, locationId, issueModelId, issueId);
    const request = {
      name,
    };

    const [issue] = await client.getIssue(request);

    console.log(`Retrieved issue: ${issue.name}`);
    console.log(`Display name: ${issue.displayName}`);
    if (issue.createTime && issue.createTime.seconds) {
      const createDate = new Date(
        Number(issue.createTime.seconds) * 1000
      ).toISOString();
      console.log(`Creation date: ${createDate}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: issue resource not found (projectId=${projectId}, locationId=${locationId}, issueModelId=${issueModelId}, issueId=${issueId}): ${err.message}`
      );
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `error: permission denied while accessing issue (projectId=${projectId}, locationId=${locationId}, issueModelId=${issueModelId}, issueId=${issueId}): ${err.message}`
      );
    } else {
      console.error(
        `error: API error occurred while getting issue (projectId=${projectId}, locationId=${locationId}, issueModelId=${issueModelId}, issueId=${issueId}): ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { getIssue };
// [END contactcenterinsights_v1_contactcenterinsights_issue_get]