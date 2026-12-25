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

// [START contactcenterinsights_v1_contactcenterinsights_export_issue_model]
'use strict';

const {ContactCenterInsightsClient} = require('@google-cloud/contact-center-insights');

const client = new ContactCenterInsightsClient();

/**
 * Exports an issue model to a Google Cloud Storage object.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID.
 * @param {string} issueModelId - The server-generated ID of the issue model.
 * @param {string} gcsDestinationObjectUri - Google Cloud Storage Object URI for the exported issue model, such as 'gs://example-bucket/example-export.json'.
 */
async function exportIssueModel(projectId, locationId, issueModelId, gcsDestinationObjectUri) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/issueModels/${issueModelId}`;

    const request = {
      name,
      gcsDestination: {
        objectUri: gcsDestinationObjectUri,
      },
    };

    // Wait for the long-running export operation to complete.
    const [operation] = await client.exportIssueModel(request);
    console.log(`Export operation initiated: ${operation.name}`);

    await operation.promise();
    console.log(`Issue Model ID: ${issueModelId}`);
    console.log(`Export destination: ${gcsDestinationObjectUri}`);
    console.log(`Export completed for issue model: ${name}`);
  } catch (err) {
    console.error(
      `error: failed to export issue model ${issueModelId} in project=${projectId} location=${locationId} destination=${gcsDestinationObjectUri}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { exportIssueModel };
// [END contactcenterinsights_v1_contactcenterinsights_export_issue_model]