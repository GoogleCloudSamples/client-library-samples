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

// [START discoveryengine_v1beta_samplequeryservice_samplequery_update]
'use strict';

const {SampleQueryServiceClient} = require('@google-cloud/discoveryengine').v1beta;
const {status} = require('@grpc/grpc-js');

const client = new SampleQueryServiceClient();

/**
 * Use the updateSampleQuery method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The geographic location of the resource, such as `global`.
 * @param {string} sampleQuerySetId - The ID of the parent sample query set.
 * @param {string} sampleQueryId - The ID of the sample query to update.
 */
async function updateSampleQuery(projectId, locationId, sampleQuerySetId, sampleQueryId) {
  try {
    const sampleQuery = {
      name: `projects/${projectId}/locations/${locationId}/sampleQuerySets/${sampleQuerySetId}/sampleQueries/${sampleQueryId}`,
      queryEntry: {
        query: 'updated sample query',
      },
    };
    const updateMask = {
      paths: ['query_entry'],
    };

    const [response] = await client.updateSampleQuery({
      sampleQuery,
      updateMask,
    });

    console.log(`Updated sample query: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: sample query not found (projectId=${projectId}, locationId=${locationId}, sampleQuerySetId=${sampleQuerySetId}, sampleQueryId=${sampleQueryId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid argument (projectId=${projectId}, locationId=${locationId}, sampleQuerySetId=${sampleQuerySetId}, sampleQueryId=${sampleQueryId}): ${err.message}`);
    } else {
      console.error(`error: failed to update sample query (projectId=${projectId}, locationId=${locationId}, sampleQuerySetId=${sampleQuerySetId}, sampleQueryId=${sampleQueryId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { updateSampleQuery };
// [END discoveryengine_v1beta_samplequeryservice_samplequery_update]