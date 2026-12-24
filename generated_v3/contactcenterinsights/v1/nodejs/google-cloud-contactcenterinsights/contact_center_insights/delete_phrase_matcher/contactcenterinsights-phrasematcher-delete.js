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

// [START contactcenterinsights_v1_contactcenterinsights_phrasematcher_delete]
'use strict';

const {ContactCenterInsightsClient} = require('@google-cloud/contact-center-insights');
const {status} = require('@grpc/grpc-js');

const client = new ContactCenterInsightsClient();

/**
 * Deletes a phrase matcher in Contact Center Insights.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region ID (for example, 'us-central1').
 * @param {string} phraseMatcherId - The ID of the phrase matcher to delete.
 */
async function deletePhraseMatcher(projectId, locationId, phraseMatcherId) {
  try {
    const name = client.phraseMatcherPath(
      projectId,
      locationId,
      phraseMatcherId
    );

    const request = {
      name,
    };

    await client.deletePhraseMatcher(request);
    console.log(`Deleted phrase matcher: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: phrase matcher not found (projectId=${projectId}, locationId=${locationId}, phraseMatcherId=${phraseMatcherId}): ${err.message}`
      );
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `error: permission denied deleting phrase matcher (projectId=${projectId}, locationId=${locationId}, phraseMatcherId=${phraseMatcherId}): ${err.message}`
      );
    } else {
      console.error(
        `error: failed to delete phrase matcher (projectId=${projectId}, locationId=${locationId}, phraseMatcherId=${phraseMatcherId}): ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { deletePhraseMatcher };
// [END contactcenterinsights_v1_contactcenterinsights_phrasematcher_delete]