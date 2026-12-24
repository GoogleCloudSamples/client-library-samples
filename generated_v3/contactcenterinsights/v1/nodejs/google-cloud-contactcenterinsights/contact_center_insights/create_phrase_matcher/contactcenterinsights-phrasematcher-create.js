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

// [START contactcenterinsights_v1_contactcenterinsights_phrasematcher_create]
'use strict';

const {ContactCenterInsightsClient} = require('@google-cloud/contact-center-insights');
const {status} = require('@grpc/grpc-js');

const client = new ContactCenterInsightsClient();

/**
 * Creates a phrase matcher in Google Cloud Contact Center Insights.
 *
 * @param {string} projectId - Google Cloud project ID.
 * @param {string} locationId - Google Cloud region or location identifier (for example, 'us-central1').
 */
async function createPhraseMatcher(projectId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;

    const rule = {
      query: 'example-phrase',
      config: {
        exactMatchConfig: {},
      },
    };

    const ruleGroup = {
      type: 'ALL_OF',
      phraseMatchRules: [rule],
    };

    const phraseMatcher = {
      displayName: 'example-phrase-matcher',
      type: 'ANY_OF',
      active: true,
      phraseMatchRuleGroups: [ruleGroup],
    };

    const request = {
      parent,
      phraseMatcher,
    };

    const [response] = await client.createPhraseMatcher(request);
    console.log(`Created phrase matcher: ${response.name}`);
    return response;
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(`Phrase matcher already exists: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`Invalid argument provided: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied: ${err.message}`);
    } else {
      console.error(`API operation failed with code ${err.code}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = {createPhraseMatcher};
// [END contactcenterinsights_v1_contactcenterinsights_phrasematcher_create]