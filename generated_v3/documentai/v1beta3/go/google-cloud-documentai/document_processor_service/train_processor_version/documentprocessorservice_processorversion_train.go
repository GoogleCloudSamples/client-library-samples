// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package main

// [START documentai_v1beta3_documentprocessorservice_train_processor_version]

import (
	"context"
	"fmt"
	"io"
	"strings"

	documentai "cloud.google.com/go/documentai/apiv1beta3"
	"cloud.google.com/go/documentai/apiv1beta3/documentaipb"
	"google.golang.org/api/iterator"
	"google.golang.org/api/option"
)

// trainProcessorVersion trains a new processor version for an existing processor.
func trainProcessorVersion(ctx context.Context, w io.Writer, projectID string, locationID string, processorID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/processors/%s", projectID, locationID, processorID)
	processorVersion := &documentaipb.ProcessorVersion{
		DisplayName: "example-processor-version",
	}

	endpoint := fmt.Sprintf("%s-documentai.googleapis.com:443", locationID)
	client, err := documentai.NewDocumentProcessorClient(ctx, option.WithEndpoint(endpoint))
	if err != nil {
		return fmt.Errorf("NewDocumentProcessorClient failed: %w", err)
	}
	defer client.Close()

	var baseProcessorVersion string
	it := client.ListProcessorVersions(ctx, &documentaipb.ListProcessorVersionsRequest{
		Parent: parent,
	})
	for {
		pv, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("ListProcessorVersions failed: %w", err)
		}
		if pv.GetGoogleManaged() && strings.Contains(pv.GetName(), "pretrained-foundation-model") {
			baseProcessorVersion = pv.GetName()
		}
	}

	req := &documentaipb.TrainProcessorVersionRequest{
		Parent:               parent,
		ProcessorVersion:     processorVersion,
		BaseProcessorVersion: baseProcessorVersion,
	}

	op, err := client.TrainProcessorVersion(ctx, req)
	if err != nil {
		return fmt.Errorf("TrainProcessorVersion failed: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("TrainProcessorVersion operation failed: %w", err)
	}

	fmt.Fprintf(w, "Processor version trained: %s\n", resp.GetProcessorVersion())
	return nil
}

// [END documentai_v1beta3_documentprocessorservice_train_processor_version]