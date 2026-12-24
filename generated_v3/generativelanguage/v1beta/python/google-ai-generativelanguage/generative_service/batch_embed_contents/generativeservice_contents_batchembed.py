# Copyright 2026 Google LLC
#
# Licensed under the Apache License, Version 2.0 (the "License");
# you may not use this file except in compliance with the License.
# You may obtain a copy of the License at
#
#     http://www.apache.org/licenses/LICENSE-2.0
#
# Unless required by applicable law or agreed to in writing, software
# distributed under the License is distributed on an "AS IS" BASIS,
# WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
# See the License for the specific language governing permissions and
# limitations under the License.

# [START generativelanguage_v1beta_generativeservice_batch_embed_contents]
import sys

import google.api_core.exceptions
from google.ai import generativelanguage_v1beta

client = generativelanguage_v1beta.GenerativeServiceClient()


def batch_embed_contents(model_id: str) -> None:
    """Use the batch_embed_contents method

    Args:
        model_id: The server-generated resource ID of the model to use for generating embeddings (for example, 'text-embedding-004'). Sourced from a ListModels response.
    """
    model = f"models/{model_id}"
    requests = [
        generativelanguage_v1beta.EmbedContentRequest(
            model=model,
            content=generativelanguage_v1beta.Content(
                parts=[generativelanguage_v1beta.Part(text="Hello world")]
            ),
        ),
        generativelanguage_v1beta.EmbedContentRequest(
            model=model,
            content=generativelanguage_v1beta.Content(
                parts=[generativelanguage_v1beta.Part(text="Batch embedding example")]
            ),
        ),
    ]

    try:
        response = client.batch_embed_contents(
            model=model,
            requests=requests,
        )
        print(f"Generated {len(response.embeddings)} embeddings.")
        for index, embedding in enumerate(response.embeddings):
            print(f"Embedding {index} vector length: {len(embedding.values)}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the requested model exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.InvalidArgument as e:
        print(
            f"Error: Verify the request arguments and model identifier format: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPIError as e:
        print(
            f"Error: BatchEmbedContents request failed for model {model}: {e}",
            file=sys.stderr,
        )
# [END generativelanguage_v1beta_generativeservice_batch_embed_contents]