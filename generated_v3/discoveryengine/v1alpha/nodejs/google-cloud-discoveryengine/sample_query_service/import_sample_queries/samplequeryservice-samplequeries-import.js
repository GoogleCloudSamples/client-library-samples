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

// [START discoveryengine_v1alpha_samplequeryservice_import_sample_queries]
'use strict';

const {SampleQueryServiceClient} = require('@google-cloud/discoveryengine').v1alpha;

const client = new SampleQueryServiceClient();

/**
 * Use the importSampleQueries method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID (for example, 'global').
 * @param {string} sampleQuerySetId - The ID of the SampleQuerySet. This is a caller-chosen identifier of an existing SampleQuerySet.
 */
async function importSampleQueries(projectId, locationId, sampleQuerySetId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/sampleQuerySets/${sampleQuerySetId}`;
    const inlineSource = {
      sampleQueries: [
        {
          queryEntry: {
            query: 'example search query',
          },
        },
      ],
    };

    const request = {
      parent,
      inlineSource,
    };

    // ImportSampleQueries is a long-running operation; await completion.
    const [operation] = await client.importSampleQueries(request);
    const [response] = await operation.promise();

    console.log('Sample queries imported successfully:', response);
  } catch (err) {
    console.error(
      `error: Failed to import sample queries for project=${projectId}, location=${locationId}, sampleQuerySet=${sampleQuerySetId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { importSampleQueries };
// [END discoveryengine_v1alpha_samplequeryservice_import_sample_queries]