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

// [START contactcenterinsights_v1_contactcenterinsights_issuemodel_delete]
'use strict';

const {ContactCenterInsightsClient} = require('@google-cloud/contact-center-insights');

/**
 * Deletes an issue model in Contact Center Insights.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location ID.
 * @param {string} issueModelId - The ID of the issue model to delete.
 */
async function deleteIssueModel(projectId, locationId, issueModelId) {
  const client = new ContactCenterInsightsClient({
    apiEndpoint: `${locationId}-contactcenterinsights.googleapis.com`,
  });

  try {
    const name = `projects/${projectId}/locations/${locationId}/issueModels/${issueModelId}`;

    // Issue models must be undeployed before deletion
    const [operation] = await client.deleteIssueModel({name});
    console.log(`Waiting for operation to delete issue model: ${name}`);

    await operation.promise();
    console.log(`Deleted issue model: ${name}`);
  } catch (err) {
    console.error(
      `error: Failed to delete issue model (projectId=${projectId}, locationId=${locationId}, issueModelId=${issueModelId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { deleteIssueModel };
// [END contactcenterinsights_v1_contactcenterinsights_issuemodel_delete]