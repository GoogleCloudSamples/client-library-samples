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

// [START contactcenterinsights_v1_contactcenterinsights_issue_delete]
'use strict';

const {ContactCenterInsightsClient} = require('@google-cloud/contact-center-insights');
const {status} = require('@grpc/grpc-js');

/**
 * Deletes an issue from an issue model.
 *
 * @param {string} projectId The Google Cloud project ID.
 * @param {string} locationId The Google Cloud region ID (for example, 'us-central1').
 * @param {string} issueModelId The server-generated ID of the parent issue model.
 * @param {string} issueId The server-generated ID of the issue to delete.
 */
async function deleteIssue(projectId, locationId, issueModelId, issueId) {
  // Initialize the Contact Center Insights client using default credentials and endpoint.
  const client = new ContactCenterInsightsClient();

  const name = `projects/${projectId}/locations/${locationId}/issueModels/${issueModelId}/issues/${issueId}`;

  try {
    const request = {
      name,
    };

    await client.deleteIssue(request);
    console.log(`Deleted issue: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: issue not found (projectId=${projectId}, locationId=${locationId}, issueModelId=${issueModelId}, issueId=${issueId}): ${err.message}`
      );
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(
        `error: precondition failed deleting issue (projectId=${projectId}, locationId=${locationId}, issueModelId=${issueModelId}, issueId=${issueId}): ${err.message}`
      );
    } else {
      console.error(
        `error: failed to delete issue (projectId=${projectId}, locationId=${locationId}, issueModelId=${issueModelId}, issueId=${issueId}): ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { deleteIssue };
// [END contactcenterinsights_v1_contactcenterinsights_issue_delete]