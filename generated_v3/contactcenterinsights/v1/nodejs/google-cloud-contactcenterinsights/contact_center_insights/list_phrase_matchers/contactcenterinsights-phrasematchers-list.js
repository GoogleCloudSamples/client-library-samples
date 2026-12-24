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

'use strict';

// [START contactcenterinsights_v1_contactcenterinsights_phrasematchers_list]

const {ContactCenterInsightsClient} = require('@google-cloud/contact-center-insights');
const {status} = require('@grpc/grpc-js');

const client = new ContactCenterInsightsClient();

/**
 * Use the listPhraseMatchers method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location ID (for example, 'us-central1').
 */
async function listPhraseMatchers(projectId, locationId) {
  try {
    const parent = client.locationPath(projectId, locationId);
    const [phraseMatchers] = await client.listPhraseMatchers({parent});

    for (const phraseMatcher of phraseMatchers) {
      console.log(`Name: ${phraseMatcher.name}`);
      console.log(`Display Name: ${phraseMatcher.displayName}`);
      console.log(`Type: ${phraseMatcher.type}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the parent resource exists and the identifiers are correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListPhraseMatchers request failed for location ${locationId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END contactcenterinsights_v1_contactcenterinsights_phrasematchers_list]

module.exports = { listPhraseMatchers };