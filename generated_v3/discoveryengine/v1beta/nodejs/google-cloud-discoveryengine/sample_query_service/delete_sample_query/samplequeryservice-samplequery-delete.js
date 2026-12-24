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

// [START discoveryengine_v1beta_samplequeryservice_samplequery_delete]
'use strict';

const {SampleQueryServiceClient} = require('@google-cloud/discoveryengine').v1beta;
const {status} = require('@grpc/grpc-js');

const client = new SampleQueryServiceClient();

/**
 * Deletes a sample query from a sample query set.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud location ID (for example, 'global').
 * @param {string} sampleQuerySetId - The ID of the SampleQuerySet parent resource (for example, 'example-sample-query-set-id').
 * @param {string} sampleQueryId - The ID of the SampleQuery to delete (for example, 'example-sample-query-id').
 */
async function deleteSampleQuery(projectId, locationId, sampleQuerySetId, sampleQueryId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/sampleQuerySets/${sampleQuerySetId}/sampleQueries/${sampleQueryId}`;

    await client.deleteSampleQuery({name});
    console.log(`Deleted sample query: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Sample query not found (project=${projectId}, location=${locationId}, sampleQuerySetId=${sampleQuerySetId}, sampleQueryId=${sampleQueryId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied (project=${projectId}, location=${locationId}, sampleQuerySetId=${sampleQuerySetId}, sampleQueryId=${sampleQueryId}): ${err.message}`);
    } else {
      console.error(`error: Failed to delete sample query (project=${projectId}, location=${locationId}, sampleQuerySetId=${sampleQuerySetId}, sampleQueryId=${sampleQueryId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteSampleQuery };
// [END discoveryengine_v1beta_samplequeryservice_samplequery_delete]