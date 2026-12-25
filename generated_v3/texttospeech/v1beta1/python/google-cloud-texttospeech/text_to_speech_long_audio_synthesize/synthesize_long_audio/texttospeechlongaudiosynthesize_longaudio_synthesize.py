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

# [START texttospeech_v1beta1_texttospeechlongaudiosynthesize_synthesize_long_audio]
import sys
import time

import google.api_core.exceptions
from google.cloud import texttospeech_v1beta1

client = texttospeech_v1beta1.TextToSpeechLongAudioSynthesizeClient()


def synthesize_long_audio(
    project_id: str, location_id: str, output_gcs_uri: str
) -> None:
    """Synthesizes long-form audio and writes the output to Cloud Storage.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location ID.
        output_gcs_uri: Specifies a Cloud Storage URI for the synthesis results.
            Must be specified in the format: gs://bucket_name/object_name, and the
            bucket must already exist.
    """
    input = texttospeech_v1beta1.SynthesisInput(
        text="Hello, world! This is a long-form audio synthesis test."
    )
    voice = texttospeech_v1beta1.VoiceSelectionParams(
        language_code="en-US",
        name="en-US-Standard-A",
    )
    audio_config = texttospeech_v1beta1.AudioConfig(
        audio_encoding=texttospeech_v1beta1.AudioEncoding.LINEAR16,
    )

    parent = f"projects/{project_id}/locations/{location_id}"

    request = texttospeech_v1beta1.SynthesizeLongAudioRequest(
        parent=parent,
        input=input,
        voice=voice,
        audio_config=audio_config,
        output_gcs_uri=output_gcs_uri,
    )

    try:
        operation = client.synthesize_long_audio(request=request)
        op_name = operation.operation.name
        print(f"Waiting for operation to complete: {op_name}")
        operations_client = client.transport.operations_client
        op = operations_client.get_operation(name=op_name)
        while not op.done:
            time.sleep(2)
            op = operations_client.get_operation(name=op_name)
        if op.HasField("error"):
            raise google.api_core.exceptions.from_grpc_status(
                status_code=op.error.code,
                message=op.error.message,
                errors=(op.error,),
                response=op,
            )
        print(f"Synthesized audio output written to: {output_gcs_uri}")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: SynthesizeLongAudio failed for project_id={project_id}, "
            f"location_id={location_id}, output_gcs_uri={output_gcs_uri}: {err}",
            file=sys.stderr,
        )
        raise
# [END texttospeech_v1beta1_texttospeechlongaudiosynthesize_synthesize_long_audio]