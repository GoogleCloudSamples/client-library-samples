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

// [START contactcenterinsights_v1_contactcenterinsights_bulk_upload_feedback_labels]
'use strict';

const {ContactCenterInsightsClient} = require('@google-cloud/contact-center-insights');
const {status} = require('@grpc/grpc-js');

const client = new ContactCenterInsightsClient();

/**
 * Bulk uploads feedback labels from a Cloud Storage CSV object.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region (for example, 'us-central1').
 * @param {string} gcsObjectUri - The Cloud Storage URI of the feedback labels CSV file.
 */
async function bulkUploadFeedbackLabels(projectId, locationId, gcsObjectUri) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const gcsSource = {
      objectUri: gcsObjectUri,
      format: 'CSV',
    };

    const request = {
      parent,
      gcsSource,
    };

    // Bulk upload feedback labels is a long-running operation
    const [operation] = await client.bulkUploadFeedbackLabels(request);
    console.log(`Operation started: ${operation.name}`);

    // Wait for the long-running operation to complete
    const [response] = await operation.promise();
    console.log('Bulk upload completed successfully:', response);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: resource not found (projectId=${projectId}, locationId=${locationId}, gcsObjectUri=${gcsObjectUri}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid argument (projectId=${projectId}, locationId=${locationId}, gcsObjectUri=${gcsObjectUri}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied (projectId=${projectId}, locationId=${locationId}, gcsObjectUri=${gcsObjectUri}): ${err.message}`);
    } else {
      console.error(`error: bulkUploadFeedbackLabels failed with code ${err.code} (projectId=${projectId}, locationId=${locationId}, gcsObjectUri=${gcsObjectUri}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { bulkUploadFeedbackLabels };
// [END contactcenterinsights_v1_contactcenterinsights_bulk_upload_feedback_labels]