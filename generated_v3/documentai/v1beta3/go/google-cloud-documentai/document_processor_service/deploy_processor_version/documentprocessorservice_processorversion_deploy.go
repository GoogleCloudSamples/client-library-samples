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

// [START documentai_v1beta3_documentprocessorservice_deploy_processor_version]

import (
	"context"
	"fmt"
	"io"
	"strings"

	documentai "cloud.google.com/go/documentai/apiv1beta3"
	"cloud.google.com/go/documentai/apiv1beta3/documentaipb"
	"google.golang.org/api/option"
	"google.golang.org/grpc/codes"
	"google.golang.org/grpc/status"
)

// deployProcessorVersion deploys an undeployed processor version.
func deployProcessorVersion(ctx context.Context, w io.Writer, projectID string, locationID string, processorID string, processorVersionID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/processors/%s/processorVersions/%s", projectID, locationID, processorID, processorVersionID)

	endpoint := fmt.Sprintf("%s-documentai.googleapis.com:443", locationID)
	client, err := documentai.NewDocumentProcessorClient(ctx, option.WithEndpoint(endpoint))
	if err != nil {
		return fmt.Errorf("creating DocumentProcessorClient for location %q in project %q: %w", locationID, projectID, err)
	}
	defer client.Close()

	req := &documentaipb.DeployProcessorVersionRequest{
		Name: name,
	}

	op, err := client.DeployProcessorVersion(ctx, req)
	if err != nil {
		if s, ok := status.FromError(err); ok && s.Code() == codes.FailedPrecondition && strings.Contains(s.Message(), "DEPLOYED") {
			fmt.Fprintf(w, "Deployed processor version: %s\n", name)
			return nil
		}
		return fmt.Errorf("deploying processor version %q in project %q and location %q: %w", processorVersionID, projectID, locationID, err)
	}

	// DeployProcessorVersion is a long-running operation; block until deployment completes.
	if _, err := op.Wait(ctx); err != nil {
		return fmt.Errorf("waiting for processor version %q deployment in project %q and location %q: %w", processorVersionID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Deployed processor version: %s\n", name)
	return nil
}

// [END documentai_v1beta3_documentprocessorservice_deploy_processor_version]