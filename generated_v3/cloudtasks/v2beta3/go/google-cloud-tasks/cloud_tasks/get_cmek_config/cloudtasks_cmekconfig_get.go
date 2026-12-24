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

// [START cloudtasks_v2beta3_cloudtasks_cmekconfig_get]

import (
	"context"
	"fmt"
	"io"

	cloudtasks "cloud.google.com/go/cloudtasks/apiv2beta3"
	taskspb "cloud.google.com/go/cloudtasks/apiv2beta3/cloudtaskspb"
	"google.golang.org/api/option"
	"google.golang.org/grpc"
	"google.golang.org/grpc/metadata"
)

// getCmekConfig retrieves the CMEK configuration for Cloud Tasks in a specific location.
func getCmekConfig(ctx context.Context, w io.Writer, projectID string, locationID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/cmekConfig", projectID, locationID)

	// Cloud Tasks CMEK service routing requires cmek_config.name in x-goog-request-params,
	// overriding the default name parameter added by the generated client.
	interceptor := func(ctx context.Context, method string, req, reply any, cc *grpc.ClientConn, invoker grpc.UnaryInvoker, opts ...grpc.CallOption) error {
		md, ok := metadata.FromOutgoingContext(ctx)
		if ok {
			md = md.Copy()
		} else {
			md = metadata.MD{}
		}
		md.Set("x-goog-request-params", fmt.Sprintf("cmek_config.name=%s", name))
		ctx = metadata.NewOutgoingContext(ctx, md)
		return invoker(ctx, method, req, reply, cc, opts...)
	}

	client, err := cloudtasks.NewClient(ctx, option.WithGRPCDialOption(grpc.WithUnaryInterceptor(interceptor)))
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	req := &taskspb.GetCmekConfigRequest{
		Name: name,
	}

	cmekConfig, err := client.GetCmekConfig(ctx, req)
	if err != nil {
		return fmt.Errorf("GetCmekConfig: %w", err)
	}

	fmt.Fprintf(w, "CMEK config name: %s\n", cmekConfig.GetName())
	fmt.Fprintf(w, "KMS key: %s\n", cmekConfig.GetKmsKey())

	return nil
}

// [END cloudtasks_v2beta3_cloudtasks_cmekconfig_get]
