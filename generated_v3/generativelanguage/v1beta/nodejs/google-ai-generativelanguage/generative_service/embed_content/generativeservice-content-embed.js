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

// [START generativelanguage_v1beta_generativeservice_embed_content]

const {GenerativeServiceClient} = require('@google-ai/generativelanguage');
const {status} = require('@grpc/grpc-js');

const client = new GenerativeServiceClient();

/**
 * Use the embedContent method
 *
 * @param {string} modelId - The ID of the model to use for embedding, retrieved from listing models.
 */
async function embedContent(modelId) {
  const model = `models/${modelId}`;
  const content = {
    parts: [{text: 'The quick brown fox jumps over the lazy dog.'}],
  };

  try {
    const [response] = await client.embedContent({
      model,
      content,
    });

    console.log(
      `Generated embedding with ${response.embedding.values.length} values.`
    );
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the model resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: embedContent request failed for model ${model}: ${err.message}`
      );
    }
  }
}

// [END generativelanguage_v1beta_generativeservice_embed_content]

module.exports = { embedContent };