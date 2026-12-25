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

// [START discoveryengine_v1alpha_samplequeryservice_samplequery_delete]
'use strict';

const {v1alpha} = require('@google-cloud/discoveryengine');
const {SampleQueryServiceClient} = v1alpha;
const {status} = require('@grpc/grpc-js');

const client = new SampleQueryServiceClient();

/**
 * Deletes a sample query from a sample query set.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud location ID (for example, 'global' or 'us-central1').
 * @param {string} sampleQuerySetId - The ID of the parent SampleQuerySet (for example, 'example-sample-query-set-id').
 * @param {string} sampleQueryId - The ID of the SampleQuery to delete (for example, 'example-sample-query-id').
 */
async function deleteSampleQuery(projectId, locationId, sampleQuerySetId, sampleQueryId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/sampleQuerySets/${sampleQuerySetId}/sampleQueries/${sampleQueryId}`;

    const request = {
      name,
    };

    await client.deleteSampleQuery(request);
    console.log(`Deleted sample query: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: sample query not found (projectId=${projectId}, locationId=${locationId}, sampleQuerySetId=${sampleQuerySetId}, sampleQueryId=${sampleQueryId}): ${err.message}`);
    } else {
      console.error(`error: failed to delete sample query (projectId=${projectId}, locationId=${locationId}, sampleQuerySetId=${sampleQuerySetId}, sampleQueryId=${sampleQueryId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteSampleQuery };
// [END discoveryengine_v1alpha_samplequeryservice_samplequery_delete]